package com.lynx.tasm.behavior;

import com.lynx.tasm.IUIRenderCreator;

/* loaded from: classes46.dex */
public class LynxUIRenderCreator implements IUIRenderCreator {
    @Override // com.lynx.tasm.IUIRenderCreator
    public ILynxUIRenderer createLynxUIRender() {
        return new LynxUIRenderer();
    }
}
