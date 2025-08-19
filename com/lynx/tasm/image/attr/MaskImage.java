package com.lynx.tasm.image.attr;

import com.lynx.tasm.behavior.ui.background.BackgroundGradientLayer;

/* loaded from: classes46.dex */
public class MaskImage implements Cloneable {
    public final BackgroundGradientLayer mGradientLayer;

    public BackgroundGradientLayer getGradientLayer() {
        return this.mGradientLayer;
    }

    public MaskImage(BackgroundGradientLayer backgroundGradientLayer) {
        this.mGradientLayer = backgroundGradientLayer;
    }
}
