package com.lynx.jsbridge;

import com.lynx.tasm.behavior.LynxContext;

/* loaded from: classes26.dex */
public class LynxContextModule extends LynxModule {
    public LynxContext mLynxContext;

    @Override // com.lynx.jsbridge.LynxModule
    public void destroy() {
        super.destroy();
    }

    public LynxContextModule(LynxContext lynxContext) {
        super(lynxContext);
        this.mLynxContext = lynxContext;
    }

    public LynxContextModule(LynxContext lynxContext, Object obj) {
        super(lynxContext, obj);
        this.mLynxContext = lynxContext;
    }
}
