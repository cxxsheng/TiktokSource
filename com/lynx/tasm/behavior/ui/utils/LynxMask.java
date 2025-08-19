package com.lynx.tasm.behavior.ui.utils;

import com.lynx.tasm.behavior.LynxContext;

/* loaded from: classes46.dex */
public class LynxMask extends LynxDrawableManager<MaskDrawable> {
    @Override // com.lynx.tasm.behavior.ui.utils.LynxDrawableManager
    public MaskDrawable createLayerDrawable() {
        return new MaskDrawable(this.mContext, this.mFontSize);
    }

    public LynxMask(LynxContext lynxContext) {
        super(lynxContext);
    }
}
